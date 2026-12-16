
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
