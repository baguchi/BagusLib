package baguchi.bagus_lib.command;

import baguchi.bagus_lib.client.dialog.DialogType;
import baguchi.bagus_lib.packet.DialogPacket;
import baguchi.bagus_lib.packet.RemoveAllDialogPacket;
import baguchi.bagus_lib.register.DialogRegister;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.ResourceArgument;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.Collection;
import java.util.Optional;

public class DialogCommand {

    private static final DynamicCommandExceptionType ERROR_INVALID_FEATURE = new DynamicCommandExceptionType(
            p_212392_ -> Component.translatable("commands.place.feature.invalid", p_212392_)
    );

    public static void register(CommandDispatcher<CommandSourceStack> p_138061_, CommandBuildContext p_214450_) {
        LiteralCommandNode<CommandSourceStack> literalcommandnode = p_138061_.register(
                Commands.literal("bagus_lib").requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS)).then(Commands.literal("dialog")
                        .then(
                                Commands.argument("targets", EntityArgument.players()).then(Commands.argument("dialog_type", ResourceArgument.resource(DialogRegister.REGISTRY_KEY)).executes(p_248155_ -> {

                                            Collection<ServerPlayer> collection = EntityArgument.getPlayers(p_248155_, "targets");

                                            if (!collection.isEmpty()) {
                                                sendDialogMessage(p_248155_.getSource(), collection, getDialogType(p_248155_, "dialog_type"));
                                            }

                                            return collection.size();
                                        })
                                )
                        )));
        LiteralCommandNode<CommandSourceStack> literalcommandnode4 = p_138061_.register(
                Commands.literal("bagus_lib").requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS)).then(Commands.literal("remove_all_dialog")
                        .then(
                                Commands.argument("targets", EntityArgument.players()).executes(p_248155_ -> {
                                    Collection<ServerPlayer> collection = EntityArgument.getPlayers(p_248155_, "targets");

                                    if (!collection.isEmpty()) {
                                        sendRemoveAllDialogMessage(p_248155_.getSource(), collection);
                                    }

                                    return collection.size();
                                })
                        )
                ));
    }

    public static Holder.Reference<DialogType> getDialogType(CommandContext<CommandSourceStack> p_249310_, String p_250729_) throws CommandSyntaxException {
        return resolveKey(p_249310_, p_250729_, DialogRegister.REGISTRY_KEY, ERROR_INVALID_FEATURE);
    }

    private static <T> Registry<T> getRegistry(CommandContext<CommandSourceStack> p_212379_, ResourceKey<? extends Registry<T>> p_212380_) {
        return p_212379_.getSource().getServer().registryAccess().lookupOrThrow(p_212380_);
    }

    private static <T> ResourceKey<DialogType> getRegistryKey(
            CommandContext<CommandSourceStack> p_212374_, String p_212375_, ResourceKey<Registry<DialogType>> p_212376_, DynamicCommandExceptionType p_212377_
    ) throws CommandSyntaxException {
        ResourceKey<?> resourcekey = p_212374_.getArgument(p_212375_, ResourceKey.class);
        Optional<ResourceKey<DialogType>> optional = resourcekey.cast(p_212376_);
        return optional.orElseThrow(() -> p_212377_.create(resourcekey));
    }

    private static <T> Holder.Reference<DialogType> resolveKey(
            CommandContext<CommandSourceStack> p_248662_, String p_252172_, ResourceKey<Registry<DialogType>> p_249701_, DynamicCommandExceptionType p_249790_
    ) throws CommandSyntaxException {
        ResourceKey<DialogType> resourcekey = getRegistryKey(p_248662_, p_252172_, p_249701_, p_249790_);
        return getRegistry(p_248662_, p_249701_).get(resourcekey).orElseThrow(() -> p_249790_.create(resourcekey.identifier()));
    }

    private static void sendRemoveAllDialogMessage(CommandSourceStack p_250209_, Collection<ServerPlayer> p_252344_) {
        for (ServerPlayer serverplayer : p_252344_) {
            PacketDistributor.sendToPlayer(serverplayer, new RemoveAllDialogPacket());

        }

        p_250209_.sendSystemMessage(Component.translatable("command.bagus_lib.remove_all_dialog"));
    }

    private static void sendDialogMessage(CommandSourceStack p_250209_, Collection<ServerPlayer> p_252344_, Holder.Reference<DialogType> p_249416_) {
        for (ServerPlayer serverplayer : p_252344_) {
            PacketDistributor.sendToPlayer(serverplayer, new DialogPacket("Command", p_249416_.value()));

        }
        p_250209_.sendSystemMessage(Component.translatable("command.bagus_lib.dialog"));
    }
}
