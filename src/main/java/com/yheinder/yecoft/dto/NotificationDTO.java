package com.yheinder.yecoft.dto;

import raven.toast.Notifications;

public record NotificationDTO(
  String Message,
  Notifications.Type type
){}
