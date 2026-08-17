package com.yheinder.yecoft.event.events;

import raven.toast.Notifications;

public record NotificationSentEvent(
  String Message,
  Notifications.Type type
){}
