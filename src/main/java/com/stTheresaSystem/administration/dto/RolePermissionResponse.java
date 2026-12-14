package com.stTheresaSystem.administration.dto;

import java.util.UUID;

public record RolePermissionResponse(
    UUID id,
    UUID roleId,
    String roleName,
    UUID permissionId,
    String permissionCode,
    String permissionName
) {}
