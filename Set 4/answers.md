# Computer Networks Lab - Set 4

> The C socket programs use POSIX APIs; compile and run them in Linux or WSL.

## 1. TCP daytime client on the well-known port

The client connects to the TCP Daytime service (port 13) and prints the
server's response. Save the source as `tcp_client.c`.

```sh
gcc -Wall -Wextra -o tcp_client tcp_client.c
./tcp_client 127.0.0.1 13
```

Port 13 is often disabled. Use only the instructor-provided lab host or a local
test service.

## 2. UDP echo service on a user-defined port

Build the client and server:

```sh
gcc -Wall -Wextra -o udp_client udp_client.c
gcc -Wall -Wextra -o udp_echo_server udp_echo_server.c
```

In one terminal:

```sh
./udp_echo_server 127.0.0.1 5083
```

In another:

```sh
./udp_client 127.0.0.1 5083 hello
```

## 3. Packet Tracer: LAN using a switch

**Devices:** three PC-PT computers, one Cisco 2960 switch, and copper
straight-through cables.

1. Start a new Packet Tracer workspace and add PC0, PC1, PC2, and a 2960 switch.
2. Connect PC0/PC1/PC2 FastEthernet0 to switch ports Fa0/1, Fa0/2, and Fa0/3.
   Wait for the links to turn green.
3. Configure static IP addresses in Desktop > IP Configuration:

   | PC | IPv4 address | Subnet mask | Gateway |
   |---|---|---|---|
   | PC0 | 192.168.1.1 | 255.255.255.0 | blank |
   | PC1 | 192.168.1.2 | 255.255.255.0 | blank |
   | PC2 | 192.168.1.3 | 255.255.255.0 | blank |

4. From PC0's Command Prompt, run `ping 192.168.1.2` and `ping 192.168.1.3`.
   Repeat from PC1 and PC2 to verify all hosts.
5. Click the switch's CLI tab and run:

   ```text
   enable
   show mac address-table
   ```

6. In Simulation mode, ping PC1 from PC0 and use Capture/Forward to observe
   the frames.

**Observation/result:** the switch learns source MAC addresses. It initially
floods a frame if its destination MAC is unknown; after learning, it forwards
frames to the appropriate port. All PCs should successfully ping one another.
