# Computer Networks Lab - Set 2

> The C socket programs use POSIX APIs; compile and run them in Linux or WSL.

## 1. TCP echo client on the well-known port

The client connects to the TCP echo service (port 7), sends a message and
prints the echoed reply. Save the source as `tcp_client.c`.

```sh
gcc -Wall -Wextra -o tcp_client tcp_client.c
./tcp_client 127.0.0.1 7 hello
```

Port 7 is often disabled. Use only the instructor-provided lab host or a local
test service.

## 2. UDP date-and-time service on a user-defined port

The UDP server responds to each datagram with its current local date and time.
Build both programs:

```sh
gcc -Wall -Wextra -o udp_daytime_server udp_daytime_server.c
gcc -Wall -Wextra -o udp_client udp_client.c
```

Start the server in one terminal and the client in another:

```sh
./udp_daytime_server 127.0.0.1 5081
./udp_client 127.0.0.1 5081 time
```

## 3. Packet Tracer: LAN using a hub

**Devices:** three PC-PT computers, one Hub-PT, and copper straight-through
cables.

1. Start a new Packet Tracer workspace and place PC0, PC1, PC2, and Hub-PT.
2. Connect each PC's FastEthernet0 to a different hub port; wait for links to
   turn green.
3. Configure static addresses in each PC's Desktop > IP Configuration:

   | PC | IPv4 address | Subnet mask | Gateway |
   |---|---|---|---|
   | PC0 | 192.168.1.1 | 255.255.255.0 | blank |
   | PC1 | 192.168.1.2 | 255.255.255.0 | blank |
   | PC2 | 192.168.1.3 | 255.255.255.0 | blank |

4. From PC0's Desktop > Command Prompt, run `ping 192.168.1.2` and
   `ping 192.168.1.3`. Test the reverse paths from the other PCs. If the first
   ping times out during ARP resolution, repeat it.
5. In Simulation mode, ping PC1 from PC0 and use Capture/Forward to inspect
   packet movement.

**Observation/result:** the hub repeats incoming frames to all other ports;
only the addressed PC processes the frame. The three PCs should successfully
ping one another.
