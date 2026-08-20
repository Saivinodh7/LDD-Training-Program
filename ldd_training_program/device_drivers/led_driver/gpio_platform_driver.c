// SPDX-License-Identifier: GPL-2.0
/*
 * Training-only GPIO platform driver.
 *
 * The GPIO property name used by the Device Tree must match the API used
 * here. This example uses the descriptor-based gpiod API and expects a
 * "gpios" property in the DT node.
 */

#include <linux/gpio/consumer.h>
#include <linux/module.h>
#include <linux/of.h>
#include <linux/platform_device.h>

struct myled_data {
	struct gpio_desc *led;
};

static int myled_probe(struct platform_device *pdev)
{
	struct myled_data *data;

	dev_info(&pdev->dev, "probe called\n");

	data = devm_kzalloc(&pdev->dev, sizeof(*data), GFP_KERNEL);
	if (!data)
		return -ENOMEM;

	data->led = devm_gpiod_get(&pdev->dev, "led", GPIOD_OUT_LOW);
	if (IS_ERR(data->led)) {
		dev_err(&pdev->dev, "failed to get LED GPIO: %ld\n",
			PTR_ERR(data->led));
		return PTR_ERR(data->led);
	}

	platform_set_drvdata(pdev, data);
	dev_info(&pdev->dev, "GPIO initialized\n");

	return 0;
}

static int myled_remove(struct platform_device *pdev)
{
	dev_info(&pdev->dev, "remove called\n");
	return 0;
}

static const struct of_device_id myled_of_match[] = {
	{ .compatible = "vinodh,my-gpio-led" },
	{ }
};
MODULE_DEVICE_TABLE(of, myled_of_match);

static struct platform_driver myled_driver = {
	.probe = myled_probe,
	.remove = myled_remove,
	.driver = {
		.name = "my-gpio-led",
		.of_match_table = myled_of_match,
	},
};

module_platform_driver(myled_driver);

MODULE_LICENSE("GPL");
MODULE_AUTHOR("LDD Training Program");
MODULE_DESCRIPTION("Training GPIO platform driver");
