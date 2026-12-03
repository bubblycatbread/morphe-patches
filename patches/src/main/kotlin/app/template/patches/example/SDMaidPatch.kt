package app.template.patches.sdmaid

import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions

val SDMAID_COMPATIBILITY = Compatibility(
    name = "SD Maid",
    packageName = "eu.thedarken.sdm"
)

@Suppress("unused")
val unlockProPatch = bytecodePatch(
    name = "Unlock Pro",
    description = "Bypasses the Pro check in SD Maid."
) {
    compatibleWith(SDMAID_COMPATIBILITY)

    execute {
        // Force the boolean method in AccountData to return true
        AccountDataFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )
    }
}
