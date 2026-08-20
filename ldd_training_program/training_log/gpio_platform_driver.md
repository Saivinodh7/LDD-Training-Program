# Task 03 - GPIO Platform Driver

## Objective

Create a platform driver whose probe function initializes a GPIO from a
Device Tree node.

## Device Tree concept

Example training node:

```dts
myled {
    compatible = "vinodh,my-gpio-led";
    /* GPIO property depends on the selected GPIO API and board wiring. */
    status = "okay";
};
```

Example pinctrl:

```dts
pinctrl_leds: ledgrp {
    fsl,pins = <
        MX6UL_PAD_SNVS_TAMPER1__GPIO5_IO01 0x1b0b0
        MX6UL_PAD_SNVS_TAMPER2__GPIO5_IO02 0x1b0b0
    >;
};
```

**Verify the actual LED wiring and GPIO property against the board schematic.**

## Driver flow

```text
Device Tree
    |
    | compatible = "vinodh,my-gpio-led"
    v
of_match_table
    |
    v
platform_driver
    |
    v
probe()
    |
    +--> obtain GPIO
    +--> configure output
    +--> set initial state
    |
    v
LED hardware
```

## Probe/remove debug

Useful messages:

```c
pr_info("myled: probe called\n");
pr_info("myled: GPIO initialized\n");
pr_info("myled: remove called\n");
```

## Observed target behavior

The practical test produced messages equivalent to:

```text
myled: probe called
myled: GPIO initialized
myled: LED ON
myled: LED OFF
myled: remove called
```

## Common compile issue

If the compiler reports:

```text
array type has incomplete element type 'struct of_device_id'
```

check that the required Device Tree/platform headers are included, for
example:

```c
#include <linux/of.h>
#include <linux/platform_device.h>
```

The exact includes depend on the kernel API being used.

## Important API note

Prefer modern descriptor-based GPIO APIs such as `gpiod_*()` for new drivers.
Older integer GPIO APIs may exist in legacy code, but should not be copied
blindly into a modern 6.x driver.
