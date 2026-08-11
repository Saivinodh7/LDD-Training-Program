# General Troubleshooting

## Identify the layer that failed

```text
Build
 |
 +-- Toolchain?
 +-- Kernel?
 +-- DTB?
 +-- U-Boot?
 +-- RootFS?
 |
 v
Boot
 |
 +-- ROM?
 +-- U-Boot?
 +-- Kernel?
 +-- DTB?
 +-- RootFS?
 |
 v
Driver
 |
 +-- Device Tree?
 +-- Pin mux?
 +-- GPIO?
 +-- Module?
```

## Useful evidence

Host:

```bash
uname -a
gcc --version
lsblk
```

Kernel:

```bash
dmesg
cat /proc/cmdline
```

U-Boot:

```text
version
printenv
bdinfo
nand info
mmc info
```

Avoid changing several layers at once. Change one thing, rebuild, boot, and
record the result.
