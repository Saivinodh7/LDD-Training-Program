# MYS-6ULX GPIO

## Training LED GPIO example

Observed pin mux example:

```dts
MX6UL_PAD_SNVS_TAMPER1__GPIO5_IO01
MX6UL_PAD_SNVS_TAMPER2__GPIO5_IO02
```

Verify the exact physical LED mapping against the schematic.

## Debug

```bash
dmesg | grep -i gpio
gpioinfo
```

If debugfs is available:

```bash
cat /sys/kernel/debug/gpio
```
