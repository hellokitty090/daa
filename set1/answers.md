

## 3. Theory: Traceroute

`traceroute` discovers the sequence of routers between a source and a
destination. It sends probe packets with a small IP Time To Live (TTL), then
increases the TTL; each router where TTL expires may return an ICMP
Time-Exceeded response. The displayed hops include responding router addresses
and round-trip times. A `*` means a probe did not receive a response before
timeout; filtering or rate limits can cause this even when the path exists.


