package com.github.cvzakharchenko.includesanalysis

import com.intellij.psi.PsiFile

internal fun relativeFilePath(file: PsiFile): String {
    val virtualFile = file.virtualFile ?: return file.name
    return pathRelativeToProject(virtualFile.path, file.project.basePath, file.name)
}

internal fun pathRelativeToProject(filePath: String, projectBasePath: String?, fileName: String): String {
    val root = projectBasePath?.replace('\\', '/')?.trimEnd('/') ?: return filePath
    val normalizedPath = filePath.replace('\\', '/')
    return when {
        normalizedPath == root -> fileName
        normalizedPath.startsWith("$root/") -> normalizedPath.removePrefix("$root/")
        else -> filePath
    }
}

internal fun formatIncludeChain(fileNames: List<String>, direction: IncludeDirection): String {
    val separator = when (direction) {
        IncludeDirection.INCLUDEES -> " > "
        IncludeDirection.INCLUDERS -> " < "
    }
    return fileNames.joinToString(separator)
}
