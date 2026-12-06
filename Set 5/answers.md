# Computer Networks Lab - Set 5

> The C socket programs use POSIX APIs; compile and run them in Linux or WSL.

## 1. UDP character-generation client on the well-known port

The client sends a request datagram to the UDP Character Generator service
(port 19) and displays the returned characters. Save the source as
`udp_client.c`.

```sh
gcc -Wall -Wextra -o udp_client udp_client.c
./udp_client 127.0.0.1 19 hello
```

Port 19 is commonly disabled. Use only the instructor-provided lab host or a
local test service.

## 2. TCP iterative echo server on a user-defined port

Build `tcp_client.c` and `tcp_echo_server.c`:

```sh
gcc -Wall -Wextra -o tcp_client tcp_client.c
gcc -Wall -Wextra -o tcp_echo_server tcp_echo_server.c
```

Start the server, then run one client at a time. The server continues accepting
clients until stopped with Ctrl+C:

```sh
./tcp_echo_server 127.0.0.1 5084
./tcp_client 127.0.0.1 5084 hello
```

## 3. Theory: Netstat

`netstat` reports information about the networking subsystem, such as active
connections, listening sockets, routing tables, and interface statistics.
Options filter the displayed information:

```sh
netstat -an
netstat -lnt
netstat -anu
netstat -rn
```

`-a` shows listening and non-listening sockets, `-n` keeps addresses and ports
numeric, `-l` shows listening sockets, `-t` selects TCP, `-u` selects UDP, and
`-r` displays the routing table. On newer Linux systems, `ss` is the usual
replacement.
