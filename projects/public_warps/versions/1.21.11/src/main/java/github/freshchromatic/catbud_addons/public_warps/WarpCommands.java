package github.freshchromatic.catbud_addons.public_warps;

import com.mojang.brigadier.tree.CommandNode;

import net.minecraft.client.multiplayer.ClientPacketListener;

final class WarpCommands {

    private WarpCommands() {
    }

    static CommandNode<?> toByNode(ClientPacketListener connection) {
        if (connection == null) {
            return null;
        }
        var node = connection.getCommands().getRoot().getChild("to");
        return node == null ? null : node.getChild("by");
    }
}