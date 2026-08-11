# i.MX6ULL Linux LED Driver

This directory is the end-to-end LED training example.

## Hardware to software path

```text
LED
 |
 v
i.MX6ULL GPIO
 |
 v
Pin Mux
 |
 v
Device Tree
 |
 v
Linux GPIO / LED subsystem
 |
 v
led.c
 |
 v
User-space test
```

## Development checklist

1. Confirm LED polarity and physical GPIO in the schematic.
2. Configure pin mux in DTS.
3. Add/verify the Device Tree node.
4. Build the DTB.
5. Build the kernel/module.
6. Boot the new kernel and DTB.
7. Check `dmesg`.
8. Load the driver if it is a module.
9. Verify the user-space interface.
10. Test LED ON/OFF.

Useful commands:

```bash
dmesg | grep -i led
dmesg | grep -i gpio
ls /sys/class/leds/
ls -l /dev
```

The exact interface depends on the driver implementation.
