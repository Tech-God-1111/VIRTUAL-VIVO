import sys
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from vvf_device_bridge import BridgeError, select_device


class SelectDeviceTests(unittest.TestCase):
    def test_selects_single_authorized_device(self):
        devices = [{"serial": "ABC123", "state": "device"}]
        self.assertEqual(select_device(devices, None), "ABC123")

    def test_requires_serial_when_multiple_devices_exist(self):
        devices = [
            {"serial": "ABC123", "state": "device"},
            {"serial": "emulator-5554", "state": "device"},
        ]
        with self.assertRaisesRegex(BridgeError, "Multiple ADB devices"):
            select_device(devices, None)
        self.assertEqual(select_device(devices, "ABC123"), "ABC123")

    def test_refuses_unauthorized_device(self):
        with self.assertRaisesRegex(BridgeError, "not authorized"):
            select_device([{"serial": "ABC123", "state": "unauthorized"}], None)

    def test_refuses_offline_device(self):
        with self.assertRaisesRegex(BridgeError, "offline"):
            select_device([{"serial": "ABC123", "state": "offline"}], None)

    def test_refuses_missing_device(self):
        with self.assertRaisesRegex(BridgeError, "No ADB device"):
            select_device([], None)

    def test_rejects_untrusted_serial_characters(self):
        with self.assertRaisesRegex(BridgeError, "unsupported characters"):
            select_device([{"serial": "ABC123", "state": "device"}], "ABC;reboot")


if __name__ == "__main__":
    unittest.main()
