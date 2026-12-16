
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
