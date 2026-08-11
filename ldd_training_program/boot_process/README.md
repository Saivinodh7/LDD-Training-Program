# Boot Process

## i.MX6ULL boot flow

```text
Power On / Reset
       |
       v
i.MX6ULL Boot ROM
       |
       v
Boot device selected
       |
       v
U-Boot
       |
       +--> board initialization
       +--> DRAM setup
       +--> environment
       +--> bootargs
       |
       +--> load kernel
       +--> load DTB
       |
       v
Linux Kernel
       |
       v
Device Tree
       |
       v
Root Filesystem
       |
       v
init / systemd / user space
```

## Artifacts

Typical Linux boot components:

```text
U-Boot
zImage
DTB
RootFS
```

## SD boot concept

```text
SD Card
 |
 +-- bootloader
 +-- zImage
 +-- DTB
 +-- rootfs
 |
 v
U-Boot
 |
 v
Linux
```

## NAND boot concept

The training board used NAND partitions similar to:

```text
gpmi-nand:
  5m   boot
  1m   env
  10m  kernel
  1m   dtb
  -    rootfs
```

Check the actual target before writing:

```text
printenv mtdparts
nand info
```

## Important lesson

Do not assume that an image built for an NXP SABRE board is suitable for the
MYS-6ULX. The machine configuration, DTB, U-Boot configuration, storage layout,
and BSP must match the target board.
