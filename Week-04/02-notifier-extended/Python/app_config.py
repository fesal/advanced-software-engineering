from dataclasses import dataclass


@dataclass(frozen=True)
class AppConfig:
    max_retries: int = 3
    email_enabled: bool = True
    sms_enabled: bool = True


_instance = AppConfig()


def get_instance():
    return _instance
