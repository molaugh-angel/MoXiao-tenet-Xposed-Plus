package com.moxiao.tenetxposedplus

import io.github.libxposed.api.XposedModule

/**
 * Modern LSPosed entry point.
 *
 * App-specific hooks are intentionally not registered yet. Each future feature
 * must be opt-in, narrowly scoped, and must not export private content.
 */
class ModuleEntry : XposedModule()
