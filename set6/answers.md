# Computer Networks Lab - Set 6

> The C socket programs use POSIX APIs; compile and run them in Linux or WSL.

## 1. TCP character-generation client on the well-known port

The client connects to the TCP Character Generator service (port 19) and
prints the characters sent by the server. Save the source as `tcp_client.c`.

```sh
gcc -Wall -Wextra -o tcp_client tcp_client.c
./tcp_client 127.0.0.1 19
```where i

Port 19 is commonly disabled. Use only the instructor-provided lab host or a
local test service.

## 2. TCP concurrent echo service on a user-defined port

The server forks a child process for each accepted client. Build both programs:

```sh
gcc -Wall -Wextra -o tcp_echo_concurrent_server tcp_echo_concurrent_server.c
gcc -Wall -Wextra -o tcp_client tcp_client.c
```

Start the server and run several clients from separate terminals:

```sh
./tcp_echo_concurrent_server 127.0.0.1 5085
./tcp_client 127.0.0.1 5085 hello
```

Each child handles its own connection while the parent returns to `accept()`.
Stop the server with Ctrl+C.

## 3. Packet Tracer: Configure a DNS server

**Devices:** one Cisco 2960 switch, three PCs, and two Server-PT devices. Use
copper straight-through cables; connect PC0/PC1/PC2 to Fa0/1/Fa0/2/Fa0/3,
Server0 (DNS) to Fa0/4, and Server1 (web) to Fa0/5.

1. Configure Server0 with static IP `192.168.1.2`, mask `255.255.255.0`.
   Configure Server1 with `192.168.1.3`, the same mask, and DNS server
   `192.168.1.2`.
2. On Server0, open Services > DNS, switch DNS to **On**, and add an A record:
   `www.mjcet.com` -> `192.168.1.3`.
3. On Server1, open Services > HTTP and switch HTTP to **On**.
4. Configure the clients with static addresses and DNS server `192.168.1.2`:

   | PC | IPv4 address | Subnet mask | DNS server |
   |---|---|---|---|
   | PC0 | 192.168.1.10 | 255.255.255.0 | 192.168.1.2 |
   | PC1 | 192.168.1.11 | 255.255.255.0 | 192.168.1.2 |
   | PC2 | 192.168.1.12 | 255.255.255.0 | 192.168.1.2 |

5. From PC0's Command Prompt, run `ping 192.168.1.2` and then
   `ping www.mjcet.com`. The name should resolve to `192.168.1.3`.
6. From PC0's Web Browser, visit `http://www.mjcet.com`. The Server1 page
   should load.
7. Switch to Simulation mode, clear old events, request `http://www.mjcet.com`,
   then use Capture/Forward to observe the DNS query to Server0, its response,
   and the subsequent HTTP traffic to Server1.

**Result:** clients resolve the configured domain to `192.168.1.3` and can
reach the web server by name.
