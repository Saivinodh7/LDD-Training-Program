# Task 09 - Peripheral Validation After DTB/Kernel Boot

## UART

```bash
ls -l /dev/ttymxc*
dmesg | grep -i tty
```

Expected device names depend on the SoC DT configuration.

## I2C

Check adapters:

```bash
ls -l /dev/i2c-*
i2cdetect -l
```

Then, for a known bus:

```bash
i2cdetect -y <bus>
```

Only probe buses/devices that are safe to scan on the actual hardware.

## SPI

Check:

```bash
ls -l /dev/spidev*
dmesg | grep -i spi
```

If no `spidev` device appears, verify the SPI controller, pinctrl, chip-select
and Device Tree configuration.

## GPIO

```bash
gpioinfo
cat /sys/kernel/debug/gpio
```

## MMC / SD

```bash
lsblk
dmesg | grep -i mmc
```

## NAND

From U-Boot:

```text
nand info
mtd list
```

From Linux:

```bash
cat /proc/mtd
dmesg | grep -i nand
```

## Ethernet

```bash
ip link
dmesg | grep -Ei 'fec|eth'
```

## Validation principle

Do not call a peripheral "working" only because its driver is loaded.
Perform an actual functional transaction whenever possible.
