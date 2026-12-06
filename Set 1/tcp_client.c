#include <arpa/inet.h>
#include <errno.h>
#include <netinet/in.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/socket.h>
#include <sys/time.h>
#include <unistd.h>

int main(int argc, char **argv)
{
    struct sockaddr_in server = {0};
    struct timeval timeout = {3, 0};
    char reply[4096];
    char *end = NULL;
    unsigned long port;
    int sock;
    ssize_t count;
    size_t total = 0;

    if (argc < 3 || argc > 4) {
        fprintf(stderr, "Usage: %s IPv4-address port [message]\n", argv[0]);
        return 2;
    }

    errno = 0;
    port = strtoul(argv[2], &end, 10);
    if (errno != 0 || end == argv[2] || *end != '\0' || port == 0 || port > 65535) {
        fprintf(stderr, "Invalid port: %s\n", argv[2]);
        return 2;
    }
    if (inet_pton(AF_INET, argv[1], &server.sin_addr) != 1) {
        fprintf(stderr, "Invalid IPv4 address: %s\n", argv[1]);
        return 2;
    }

    server.sin_family = AF_INET;
    server.sin_port = htons((unsigned short)port);
    sock = socket(AF_INET, SOCK_STREAM, 0);
    if (sock < 0) {
        perror("socket");
        return 1;
    }
    if (setsockopt(sock, SOL_SOCKET, SO_RCVTIMEO, &timeout, sizeof(timeout)) < 0) {
        perror("setsockopt");
        close(sock);
        return 1;
    }
    if (connect(sock, (struct sockaddr *)&server, sizeof(server)) < 0) {
        perror("connect");
        close(sock);
        return 1;
    }
    if (argc == 4) {
        size_t sent = 0;
        size_t length = strlen(argv[3]);
        while (sent < length) {
            ssize_t n = send(sock, argv[3] + sent, length - sent, 0);
            if (n < 0) {
                perror("send");
                close(sock);
                return 1;
            }
            sent += (size_t)n;
        }
        if (shutdown(sock, SHUT_WR) < 0) {
            perror("shutdown");
            close(sock);
            return 1;
        }
    }

    while (total < sizeof(reply) &&
           (count = recv(sock, reply, sizeof(reply), 0)) > 0) {
        fwrite(reply, 1, (size_t)count, stdout);
        total += (size_t)count;
    }
    if (count < 0) {
        if (argc != 3 || total == 0 ||
            (errno != EAGAIN && errno != EWOULDBLOCK)) {
            perror("recv");
            close(sock);
            return 1;
        }
    }
    if (argc == 4 || count == 0) {
        putchar('\n');
    }
    close(sock);
    return 0;
}
