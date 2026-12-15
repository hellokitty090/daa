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
    struct timeval timeout = {5, 0};
    char reply[4096];
    const char *message;
    char *end = NULL;
    unsigned long port;
    ssize_t received;
    int sock;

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

    message = argc == 4 ? argv[3] : "hello";
    server.sin_family = AF_INET;
    server.sin_port = htons((unsigned short)port);

    sock = socket(AF_INET, SOCK_DGRAM, 0);
    if (sock < 0) {
        perror("socket");
        return 1;
    }
    if (setsockopt(sock, SOL_SOCKET, SO_RCVTIMEO, &timeout, sizeof(timeout)) < 0) {
        perror("setsockopt");
        close(sock);
        return 1;
    }
    if (sendto(sock, message, strlen(message), 0,
               (struct sockaddr *)&server, sizeof(server)) < 0) {
        perror("sendto");
        close(sock);
        return 1;
    }

    received = recvfrom(sock, reply, sizeof(reply), 0, NULL, NULL);
    if (received < 0) {
        perror("recvfrom");
        close(sock);
        return 1;
    }
    printf("Reply (%zd bytes): ", received);
    fwrite(reply, 1, (size_t)received, stdout);
    putchar('\n');
    close(sock);
    return 0;
}
