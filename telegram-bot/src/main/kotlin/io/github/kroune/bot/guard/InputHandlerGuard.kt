package io.github.kroune.bot.guard

import eu.vendeli.tgbot.TelegramBot
import eu.vendeli.tgbot.interfaces.helper.Guard
import eu.vendeli.tgbot.types.User
import eu.vendeli.tgbot.types.component.ProcessedUpdate

/**
 * Composed guard for @InputHandler functions.
 *
 * The library's @InputHandler has no `scope` parameter, so it fires for ANY update
 * type (including MY_CHAT_MEMBER, CALLBACK_QUERY, etc.) when the user has an active
 * input listener set. This guard:
 *  1. Silently rejects non-message updates before they reach handlers that call
 *     `update.origin.message!!` — preventing NPE.
 *  2. Delegates to BotStartedGuard to reject messages from unregistered chats.
 *
 * Since @Guard is not repeatable, this replaces stacking BotStartedGuard separately.
 */
object InputHandlerGuard : Guard {
    override suspend fun condition(user: User?, update: ProcessedUpdate, bot: TelegramBot): Boolean {
        if (update.origin.message == null) return false
        return BotStartedGuard.condition(user, update, bot)
    }
}
