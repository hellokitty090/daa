#include <arpa/inet.h>
#include <errno.h>
#include <netinet/in.h>
#include <stdio.h>
#include <stdlib.h>
#include <sys/socket.h>
#include <unistd.h>

int main(int argc, char **argv)
{
    struct sockaddr_in address = {0};
    char buffer[4096];
    char *end = NULL;
    unsigned long port;
    int sock;

    if (argc != 3) {
        fprintf(stderr, "Usage: %s bind-IPv4-address port\n", argv[0]);
        return 2;
    }
    errno = 0;
    port = strtoul(argv[2], &end, 10);
    if (errno != 0 || end == argv[2] || *end != '\0' || port == 0 || port > 65535) {
        fprintf(stderr, "Invalid port: %s\n", argv[2]);
        return 2;
    }
    if (inet_pton(AF_INET, argv[1], &address.sin_addr) != 1) {
        fprintf(stderr, "Invalid IPv4 address: %s\n", argv[1]);
        return 2;
    }
    address.sin_family = AF_INET;
    address.sin_port = htons((unsigned short)port);

    sock = socket(AF_INET, SOCK_DGRAM, 0);
    if (sock < 0) {
        perror("socket");
        return 1;
    }
    if (bind(sock, (struct sockaddr *)&address, sizeof(address)) < 0) {
        perror("bind");
        close(sock);
        return 1;
    }
    printf("UDP echo server listening on %s:%lu\n", argv[1], port);
    for (;;) {
        struct sockaddr_in client = {0};
        socklen_t client_length = sizeof(client);
        ssize_t received = recvfrom(sock, buffer, sizeof(buffer), 0,
                                   (struct sockaddr *)&client, &client_length);
        if (received < 0) {
            if (errno == EINTR) {
                continue;
            }
            perror("recvfrom");
            close(sock);
            return 1;
        }
        if (sendto(sock, buffer, (size_t)received, 0,
                   (struct sockaddr *)&client, client_length) < 0) {
            perror("sendto");
        }
    }
}
