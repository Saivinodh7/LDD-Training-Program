# MYS-6ULX Troubleshooting

## U-Boot

```text
printenv
printenv bootcmd
printenv bootargs
nand info
nand bad
mmc info
```

## Kernel

```bash
dmesg
dmesg | grep -i gpio
dmesg | grep -i led
cat /proc/cmdline
```

## Device Tree

```bash
ls /proc/device-tree/
```

## Common training issues

- Wrong MACHINE
- Wrong DTB
- Wrong NAND offset
- Wrong kernel size
- Missing kernel firmware
- Wrong cross compiler
- Incorrect pin mux
- Driver not built/loaded
- RootFS mismatch
