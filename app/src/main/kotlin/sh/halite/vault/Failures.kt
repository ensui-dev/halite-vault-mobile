package sh.halite.vault

import sh.halite.core.CoreException

/**
 * The core's storage failure: the vault's files couldn't be read or written (vault.md, "Storage
 * errors"). The core's own sentence for it isn't shown; this one is, on unlock and on any change.
 */
const val STORAGE_FAILED =
    "Halite Vault couldn't read or save your accounts. Try again, and if it keeps failing, check that this phone has free space and restart it."

/**
 * The sentence a screen shows for [e]: Vault's own for a storage failure, otherwise the
 * exception's message (the core's sentences are written to be shown). No system text is shown
 * for a storage failure (vault.md §2).
 */
fun shown(e: Throwable): String? = when (e) {
    is CoreException.Io -> STORAGE_FAILED
    else -> e.message
}
