from dataclasses import dataclass


@dataclass(frozen=True)
class AppConfig:
    max_retries: int = 3
    email_enabled: bool = True
    sms_enabled: bool = True


_instance = None


def get_instance():
    global _instance
    if _instance is None:
        _instance = AppConfig()
    return _instance
