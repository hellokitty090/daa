#include <arpa/inet.h>
#include <errno.h>
#include <netinet/in.h>
#include <signal.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/socket.h>
#include <sys/types.h>
#include <sys/wait.h>
#include <unistd.h>

static int echo_client(int client)
{
    char buffer[4096];
    ssize_t received;

    while ((received = recv(client, buffer, sizeof(buffer), 0)) > 0) {
        size_t sent = 0;
        while (sent < (size_t)received) {
            ssize_t n = send(client, buffer + sent, (size_t)received - sent, 0);
            if (n < 0) {
                if (errno == EINTR) {
                    continue;
                }
                perror("send");
                return -1;
            }
            sent += (size_t)n;
        }
    }
    if (received < 0) {
        perror("recv");
        return -1;
    }
    return 0;
}

int main(int argc, char **argv)
{
    struct sockaddr_in address = {0};
    char *end = NULL;
    unsigned long port;
    int listener;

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

    listener = socket(AF_INET, SOCK_STREAM, 0);
    if (listener < 0) {
        perror("socket");
        return 1;
    }
    if (bind(listener, (struct sockaddr *)&address, sizeof(address)) < 0) {
        perror("bind");
        close(listener);
        return 1;
    }
    if (listen(listener, 16) < 0) {
        perror("listen");
        close(listener);
        return 1;
    }
    signal(SIGCHLD, SIG_IGN);
    printf("Concurrent echo server listening on %s:%lu\n", argv[1], port);
    for (;;) {
        int client = accept(listener, NULL, NULL);
        pid_t child;
        if (client < 0) {
            if (errno == EINTR) {
                continue;
            }
            perror("accept");
            close(listener);
            return 1;
        }
        child = fork();
        if (child < 0) {
            perror("fork");
            close(client);
            continue;
        }
        if (child == 0) {
            close(listener);
            (void)echo_client(client);
            close(client);
            _exit(0);
        }
        close(client);
    }
}
