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
        var parsed = connection.commandSuggestions().parse("to by", connection.getSuggestionsProvider()).parseResults();
        var nodes = parsed.getContext().getLastChild().getNodes();
        if (nodes.isEmpty()) {
            return null;
        }
        var last = nodes.getLast().getNode();
        return "by".equals(last.getName()) ? last : null;
    }
}
