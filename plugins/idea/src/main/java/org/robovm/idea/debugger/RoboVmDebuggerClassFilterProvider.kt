/*
 * Copyright (C) 2025 The MobiVM Contributors
 *
 * This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU General Public License
 * as published by the Free Software Foundation; either version 2
 * of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/gpl-2.0.html>.
 */
package org.robovm.idea.debugger

import com.intellij.ui.classFilter.ClassFilter
import com.intellij.ui.classFilter.DebuggerClassFilterProvider

/**
 * Provides stepping filters so the debugger does not step into RoboVM runtime internal classes.
 */
class RoboVmDebuggerClassFilterProvider : DebuggerClassFilterProvider {
    private val filters = listOf(
        ClassFilter("dalvik.*"),
        ClassFilter("libcore.*")
    )

    override fun getFilters(): List<ClassFilter> = filters
}
