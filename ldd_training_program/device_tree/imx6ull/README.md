# i.MX6ULL Device Tree

Add the customized MYS-6ULX DTS/DTSI files here.

## Training LED pinctrl

Observed example:

```dts
pinctrl_leds: ledgrp {
    fsl,pins = <
        MX6UL_PAD_SNVS_TAMPER1__GPIO5_IO01 0x1b0b0
        MX6UL_PAD_SNVS_TAMPER2__GPIO5_IO02 0x1b0b0
    >;
};
```

Keep the complete customized DTS/DTSI in this directory when you are ready.
