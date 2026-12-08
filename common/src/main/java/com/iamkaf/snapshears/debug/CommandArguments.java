package com.iamkaf.snapshears.debug;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
//? if >=26.4 {
/*import net.minecraft.commands.arguments.BooleanArgument;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.commands.arguments.StringArgument;
*///?} else {
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
//?}

/** Primitive command arguments. From 26.4, commands accept only Minecraft's own argument types. */
final class CommandArguments {
    private CommandArguments() {
    }

    //? if >=26.4 {
    /*static ArgumentType<Integer> integer(int min, int max) {
        return IntegerArgument.integer(min, max);
    }

    static int getInteger(CommandContext<?> context, String name) {
        return IntegerArgument.getInteger(context, name);
    }

    static ArgumentType<Boolean> bool() {
        return BooleanArgument.bool();
    }

    static boolean getBool(CommandContext<?> context, String name) {
        return BooleanArgument.getBool(context, name);
    }

    static ArgumentType<String> greedyString() {
        return StringArgument.greedyString();
    }

    static String getString(CommandContext<?> context, String name) {
        return StringArgument.getString(context, name);
    }
    *///?} else {
    static ArgumentType<Integer> integer(int min, int max) {
        return IntegerArgumentType.integer(min, max);
    }

    static int getInteger(CommandContext<?> context, String name) {
        return IntegerArgumentType.getInteger(context, name);
    }

    static ArgumentType<Boolean> bool() {
        return BoolArgumentType.bool();
    }

    static boolean getBool(CommandContext<?> context, String name) {
        return BoolArgumentType.getBool(context, name);
    }

    static ArgumentType<String> greedyString() {
        return StringArgumentType.greedyString();
    }

    static String getString(CommandContext<?> context, String name) {
        return StringArgumentType.getString(context, name);
    }
    //?}
}
