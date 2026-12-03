package app.template.patches.sdmaid

import app.morphe.patcher.Fingerprint

@Suppress("unused")
object AccountDataFingerprint : Fingerprint(
    // We are looking for the class by its real name
    definingClass = "Leu/thedarken/sdm/main/core/upgrades/account/AccountData;",
    // And looking for a method that returns a boolean
    returnType = "Z"
)
