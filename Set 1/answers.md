# Computer Networks Lab - Set 1

> The C socket programs use POSIX APIs; compile and run them in Linux or WSL.

## 1. UDP echo client on the well-known port

The client sends a short datagram and prints the reply from the UDP echo service
(port 7). Save the source as `udp_client.c`.

```sh
gcc -Wall -Wextra -o udp_client udp_client.c
./udp_client 127.0.0.1 7 hello
```

Port 7 must be served by the target machine. It is often disabled; use only the
instructor-provided lab host or a local test service.

## 2. TCP iterative echo service on a user-defined port

The server accepts one client at a time, echoes its bytes, then waits for the
next client. Build both programs:

```sh
gcc -Wall -Wextra -o tcp_echo_server tcp_echo_server.c
gcc -Wall -Wextra -o tcp_client tcp_client.c
```

In one terminal:

```sh
./tcp_echo_server 127.0.0.1 5080
```

In another terminal:

```sh
./tcp_client 127.0.0.1 5080 hello
```

Use a loopback address for a same-machine lab. For a multi-machine lab, bind
only to the instructor-approved private lab interface and use that machine's
address as the client destination.

## 3. Theory: Traceroute

`traceroute` discovers the sequence of routers between a source and a
destination. It sends probe packets with a small IP Time To Live (TTL), then
increases the TTL; each router where TTL expires may return an ICMP
Time-Exceeded response. The displayed hops include responding router addresses
and round-trip times. A `*` means a probe did not receive a response before
timeout; filtering or rate limits can cause this even when the path exists.

Example:

```sh
traceroute -4 -n example.com
```

Options: `-4` selects IPv4, `-n` avoids reverse DNS lookups, and `-m 20` sets a
20-hop maximum.
