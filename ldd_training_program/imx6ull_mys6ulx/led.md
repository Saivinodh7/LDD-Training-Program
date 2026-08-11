# MYS-6ULX LED

## Complete path

```text
LED hardware
   |
   v
i.MX6ULL PAD
   |
   v
Pin mux
   |
   v
GPIO controller
   |
   v
Device Tree
   |
   v
Linux driver
   |
   v
User space
```

## Training pinctrl example

```dts
pinctrl_leds: ledgrp {
    fsl,pins = <
        MX6UL_PAD_SNVS_TAMPER1__GPIO5_IO01 0x1b0b0
        MX6UL_PAD_SNVS_TAMPER2__GPIO5_IO02 0x1b0b0
    >;
};
```

Add the final customized `led.c` and complete DTS node after validation.
