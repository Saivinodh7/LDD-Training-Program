# Task 04 - Device Tree, Pin Mux and GPIO Debugging

## Objective

Understand the relationship between a physical pin, its mux function, a GPIO
controller and a Linux driver.

## Pin mux path

```text
Physical SoC PAD
      |
      v
IOMUXC configuration
      |
      v
GPIO function selected
      |
      v
Device Tree pinctrl group
      |
      v
Driver requests GPIO
```

## Useful target checks

```bash
ls /proc/device-tree/
find /proc/device-tree -maxdepth 2 -type f | sort
dmesg | grep -i gpio
dmesg | grep -i pinctrl
```

If available:

```bash
gpioinfo
cat /sys/kernel/debug/gpio
```

## Debug checklist

1. Check the DTB actually loaded by U-Boot.
2. Confirm the node is visible under `/proc/device-tree`.
3. Confirm `compatible`.
4. Confirm `status = "okay"`.
5. Confirm pinctrl state.
6. Confirm the GPIO controller is enabled.
7. Confirm the physical LED is connected to the selected pad.
8. Check driver `probe()` logs.

## Important distinction

`/proc/device-tree` shows the Device Tree data visible to the running kernel.
It does not prove that every property is valid for the driver or that the
physical pin is wired as expected.
