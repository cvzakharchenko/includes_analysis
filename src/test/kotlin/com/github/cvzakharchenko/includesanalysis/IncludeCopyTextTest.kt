package com.github.cvzakharchenko.includesanalysis

import org.junit.Assert.assertEquals
import org.junit.Test

class IncludeCopyTextTest {
    @Test
    fun `uses a project-relative path for project files`() {
        assertEquals(
            "include/child.hpp",
            pathRelativeToProject("C:/project/include/child.hpp", "C:/project", "child.hpp"),
        )
    }

    @Test
    fun `uses the full path for files outside the project`() {
        assertEquals(
            "C:/sdk/include/child.hpp",
            pathRelativeToProject("C:/sdk/include/child.hpp", "C:/project", "child.hpp"),
        )
    }

    @Test
    fun `does not treat a sibling path with the same prefix as project-relative`() {
        assertEquals(
            "C:/project-other/child.hpp",
            pathRelativeToProject("C:/project-other/child.hpp", "C:/project", "child.hpp"),
        )
    }

    @Test
    fun `formats includee chains with forward angle brackets`() {
        assertEquals(
            "rootInclude.hpp > child.hpp > grandChild.hpp",
            formatIncludeChain(
                listOf("rootInclude.hpp", "child.hpp", "grandChild.hpp"),
                IncludeDirection.INCLUDEES,
            ),
        )
    }

    @Test
    fun `formats includer chains with backward angle brackets`() {
        assertEquals(
            "rootInclude.hpp < child.hpp < grandChild.hpp",
            formatIncludeChain(
                listOf("rootInclude.hpp", "child.hpp", "grandChild.hpp"),
                IncludeDirection.INCLUDERS,
            ),
        )
    }
}
