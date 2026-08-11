# MYS-6ULX / Viyara i.MX6ULL

## Observed board information

```text
CPU:     i.MX6ULL rev1.1
DRAM:    256 MiB
NAND:    256 MiB
U-Boot:  2020.04
Board:   VIYARA MX6ULL IOT Board
```

## Storage layout observed in U-Boot

```text
gpmi-nand:
  5m   boot
  1m   env
  10m  kernel
  1m   dtb
  -    rootfs
```

## Serial console

Observed:

```text
console=ttymxc0,115200
```

## Boot from NAND

```text
nand read ${loadaddr} 0x600000 0xA00000
nand read ${fdt_addr} 0x1000000 0x100000
bootz ${loadaddr} - ${fdt_addr}
```

## Board workflow

```text
Build U-Boot / Kernel / DTB
          |
          v
       SD Card
          |
          v
       U-Boot
          |
          +--> Test from SD
          |
          +--> Write kernel to NAND
          +--> Write DTB to NAND
          |
          v
       NAND Boot
          |
          v
       Linux
          |
          v
      LED / Drivers
```
