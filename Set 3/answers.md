# Computer Networks Lab - Set 3

> The C socket programs use POSIX APIs; compile and run them in Linux or WSL.

## 1. UDP daytime client on the well-known port

The client sends a request datagram to the UDP Daytime service (port 13) and
prints its text response. Save the source as `udp_client.c`.

```sh
gcc -Wall -Wextra -o udp_client udp_client.c
./udp_client 127.0.0.1 13 time
```

The service is commonly disabled. Use only the instructor-provided lab host or
a local test service.

## 2. TCP iterative echo service on a user-defined port

Build `tcp_client.c` and `tcp_echo_server.c` as in Set 1. The iterative server
handles one connected client at a time:

```sh
gcc -Wall -Wextra -o tcp_client tcp_client.c
gcc -Wall -Wextra -o tcp_echo_server tcp_echo_server.c
```

Run the server in one terminal and the client in another:

```sh
./tcp_echo_server 127.0.0.1 5082
./tcp_client 127.0.0.1 5082 hello
```

## 3. Theory: Ifconfig

`ifconfig` displays or configures network-interface parameters, including
interface state, IPv4/IPv6 addresses, netmask, broadcast address, and MTU.
With no interface argument it displays active interfaces; `-a` includes
inactive ones. Administrative changes (such as bringing an interface up/down
or changing its address) require appropriate privileges and can interrupt
network access.

Examples:

```sh
ifconfig
ifconfig -a
ifconfig eth0
```

On many current Linux distributions, `ip address` is the maintained
replacement for displaying addresses.
