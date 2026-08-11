# i.MX6ULL Pin Multiplexing

An i.MX6ULL pad can be routed to different peripheral functions.

```text
i.MX6ULL PAD
    |
    +--> GPIO
    +--> UART
    +--> I2C
    +--> SPI
    +--> other alternate functions
```

## LED example from the training

```dts
pinctrl_leds: ledgrp {
    fsl,pins = <
        MX6UL_PAD_SNVS_TAMPER1__GPIO5_IO01 0x1b0b0
        MX6UL_PAD_SNVS_TAMPER2__GPIO5_IO02 0x1b0b0
    >;
};
```

The first part selects the pad and alternate function.

The second value is the pad control/electrical configuration.

## Verification

After boot:

```bash
dmesg | grep -i gpio
cat /sys/kernel/debug/pinctrl/*/pinmux-pins 2>/dev/null
cat /sys/kernel/debug/pinctrl/*/pins 2>/dev/null
```

Debugfs must be mounted/enabled for the pinctrl debug files.
