# GPIO Pin Mux

## Concept

```text
PAD
 |
 v
GPIO function selected by pinctrl
 |
 v
GPIO controller
 |
 v
Linux GPIO subsystem
 |
 v
Driver
```

## Debug

```bash
gpioinfo
```

If libgpiod tools are installed.

Also:

```bash
dmesg | grep -i gpio
```

Use the board schematic to confirm the physical LED/pin mapping.
