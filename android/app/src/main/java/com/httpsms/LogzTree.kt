package com.httpsms

import android.content.Context
import timber.log.Timber

/** kfcomm self-host patch: local-only log tree (the upstream tree posted every log line to Axiom). */
class LogzTree(val context: Context): Timber.DebugTree()
