package com.example.salarymgmt.domain;

public enum EmployeeStatus {
  ACTIVE("Đang làm việc"),
  INACTIVE("Ngừng làm việc"),
  ON_LEAVE("Đang nghỉ phép");

  private final String displayName;

  EmployeeStatus(String displayName) {
    this.displayName = displayName;
  }

  public String getDisplayName() {
    return displayName;
  }
}
