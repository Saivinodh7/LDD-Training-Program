// SPDX-License-Identifier: GPL-2.0
/*
 * Minimal out-of-tree kernel module used by the LDD training program.
 */

#include <linux/init.h>
#include <linux/module.h>

static int __init hello_driver_init(void)
{
    pr_info("Hello World: Driver loaded\n");
    return 0;
}

static void __exit hello_driver_exit(void)
{
    pr_info("Hello World: Driver unloaded\n");
}

module_init(hello_driver_init);
module_exit(hello_driver_exit);

MODULE_LICENSE("GPL");
MODULE_AUTHOR("LDD Training Program");
MODULE_DESCRIPTION("Minimal Linux kernel module training example");
