package org.lsposed.corepatch

import org.lsposed.corepatch.App.Companion.rwPrefs
import org.lsposed.corepatch.XposedHelper.prefs

object Config {
    const val BYPASS_DOWNGRADE = "downgrade"
    const val BYPASS_MIN_SDK = "bypass_min_sdk"
    const val BYPASS_VERIFICATION = "bypass_verification"
    const val ALLOW_UNSIGNED_APK = "allow_unsigned_apk"
    const val DISTRUST_SYSTEM_INSTALLER = "distrust_system_installer"
    const val BYPASS_RESOURCE_ARSC_RESTRICTIONS = "bypass_resource_arsc_restrictions"
    const val BYPASS_DIGEST = "bypass_digest"
    const val BYPASS_EXACT_SIGNATURE_MATCH = "bypass_exact_sig_match"
    const val USE_PREVIOUS_SIGNATURES = "use_previous_signatures"
    const val ALLOW_HIDDEN_APIS_FOR_SYSTEM_APPS = "allow_hidden_apis_for_system_apps"
    const val BYPASS_SHARED_USER = "bypass_shared_user"
    const val DISABLE_VERIFICATION_AGENT = "disable_verification_agent"
    const val DISABLE_DEVELOPER_VERIFICATION = "disable_developer_verification"
    const val DISABLE_HYPEROS_ADB_INSTALL_RESTRICTIONS = "disable_hyperos_adb_install_restrictions"
    const val BYPASS_BLOCK = "bypass_block"

    private val allConfig = arrayOf(
        BYPASS_DOWNGRADE,
        BYPASS_MIN_SDK,
        BYPASS_VERIFICATION,
        ALLOW_UNSIGNED_APK,
        DISTRUST_SYSTEM_INSTALLER,
        BYPASS_RESOURCE_ARSC_RESTRICTIONS,
        BYPASS_DIGEST,
        BYPASS_EXACT_SIGNATURE_MATCH,
        USE_PREVIOUS_SIGNATURES,
        ALLOW_HIDDEN_APIS_FOR_SYSTEM_APPS,
        BYPASS_SHARED_USER,
        DISABLE_VERIFICATION_AGENT,
        DISABLE_DEVELOPER_VERIFICATION,
        DISABLE_HYPEROS_ADB_INSTALL_RESTRICTIONS,
        BYPASS_BLOCK
    )

    /** 只列开启的开关，压成一行，免得每次热重载刷十几行 */
    fun printAllConfig() {
        val enabled = allConfig.filter { prefs.getBoolean(it, false) }
        XposedHelper.log(
            "config: " + if (enabled.isEmpty()) "(all off)" else enabled.joinToString(", ")
        )
    }

    fun isBypassDowngradeEnabled(): Boolean {
        return prefs.getBoolean(BYPASS_DOWNGRADE, false)
    }

    fun isBypassMinSdkEnabled(): Boolean {
        return prefs.getBoolean(BYPASS_MIN_SDK, false)
    }

    fun isBypassVerificationEnabled(): Boolean {
        return prefs.getBoolean(BYPASS_VERIFICATION, false)
    }

    /**
     * 是否允许安装「完全没有签名材料」的 APK。默认关闭。
     *
     * 这是最容易被检测的能力：任何应用提交一个未签名 APK、再读安装会话的
     * EXTRA_STATUS，就能确认 pm 被改过。而「有签名但校验不通过」的包不需要
     * 这一项 —— 它们走 isBypassVerificationEnabled() 那条路，检测面小得多。
     */
    fun isAllowUnsignedApkEnabled(): Boolean {
        return prefs.getBoolean(ALLOW_UNSIGNED_APK, false)
    }

    /**
     * 严格调用者门控：不额外信任 system(1000) 身份发起的安装。
     *
     * root / shell / 系统安装器始终被信任（系统安装器的 UID 不可伪造，
     * 信任它不增加检测面），这个开关只影响"是否额外信任以 system 身份提交安装的
     * 系统组件"。
     */
    /**
     * 不信任系统安装器发起的安装。
     *
     * 任何应用都能通过 Intent 拉起系统安装器，诱导用户点"安装"，那条路的身份就是
     * 系统安装器。开启此项后只有 root / shell 的安装被信任，只能用
     * su -c pm install / adb install 安装。
     */
    fun isDistrustSystemInstallerEnabled(): Boolean {
        return prefs.getBoolean(DISTRUST_SYSTEM_INSTALLER, false)
    }


    fun isBypassResourceArscRestrictionsEnabled(): Boolean {
        return prefs.getBoolean(BYPASS_RESOURCE_ARSC_RESTRICTIONS, false)
    }

    fun isBypassDigestEnabled(): Boolean {
        return prefs.getBoolean(BYPASS_DIGEST, false)
    }

    fun isBypassExactSignatureMatch(): Boolean {
        return prefs.getBoolean(BYPASS_EXACT_SIGNATURE_MATCH, false)
    }

    fun isUsePreviousSignaturesEnabled(): Boolean {
        return prefs.getBoolean(USE_PREVIOUS_SIGNATURES, false)
    }

    fun isAllowHiddenApisForSystemAppsEnabled(): Boolean {
        return prefs.getBoolean(ALLOW_HIDDEN_APIS_FOR_SYSTEM_APPS, false)
    }

    fun isBypassSharedUserEnabled(): Boolean {
        return prefs.getBoolean(BYPASS_SHARED_USER, false)
    }

    fun isDisableVerificationAgentEnabled(): Boolean {
        return prefs.getBoolean(DISABLE_VERIFICATION_AGENT, false)
    }

    fun isDisableDeveloperVerificationEnabled(): Boolean {
        return prefs.getBoolean(DISABLE_DEVELOPER_VERIFICATION, false)
    }

    fun isDisableHyperOsAdbInstallRestrictionsEnabled(): Boolean {
        return prefs.getBoolean(DISABLE_HYPEROS_ADB_INSTALL_RESTRICTIONS, false)
    }

    fun isBypassBlockEnabled(): Boolean {
        return prefs.getBoolean(BYPASS_BLOCK, false)
    }

    fun getConfig(key: String): Boolean {
        return rwPrefs?.getBoolean(key, false) ?: false
    }

    fun setConfig(key: String, value: Boolean) {
        rwPrefs?.edit()?.putBoolean(key, value)?.apply()
    }
}
