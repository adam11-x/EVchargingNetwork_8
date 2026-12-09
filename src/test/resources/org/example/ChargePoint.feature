Feature: manage Charge Points
  As Owner, I want to manage the Charge Points of my Charging Stations,
  so that Customers can charge with the Charging Mode they need.

  Background:
    Given an empty list of Charging Stations
    And the Owner creates a Charging Station "Wien Hauptbahnhof" with address "Am Hauptbahnhof 1, 1100 Wien"

  # US-O2.1 create Charge Point with Charging Mode (AC/DC)
  Scenario: Owner creates a Charge Point with Charging Mode AC
    When the Owner creates a Charge Point "WHB-01" with Charging Mode "AC" at the Charging Station "Wien Hauptbahnhof"
    Then the Charging Station "Wien Hauptbahnhof" has 1 Charge Point
    And the Charge Point "WHB-01" has the Charging Mode "AC" and the Operating Status "AVAILABLE"

  Scenario: A sixth Charge Point is rejected
    Given the Charging Station "Wien Hauptbahnhof" has the following Charge Points:
      | chargePointID | chargingMode |
      | WHB-01        | AC           |
      | WHB-02        | AC           |
      | WHB-03        | DC           |
      | WHB-04        | DC           |
      | WHB-05        | DC           |
    When the Owner creates a Charge Point "WHB-06" with Charging Mode "DC" at the Charging Station "Wien Hauptbahnhof"
    Then the Charge Point is rejected with the message "A Charging Station can have at most 5 Charge Points"
    And the Charging Station "Wien Hauptbahnhof" has 5 Charge Points

  Scenario: Charge Point at an unknown Charging Station is rejected
    When the Owner creates a Charge Point "XXX-01" with Charging Mode "AC" at the Charging Station "Wien Nirgendwo"
    Then the Charge Point is rejected with the message "Charging Station not found"

  # US-O2.2 read Charge Points of a Charging Station
  Scenario: Owner reads the Charge Points of all 10 Charging Stations
    Given the following Charging Stations with Charge Points:
      | chargingStation   | address                                | chargePointID | chargingMode |
      | Wien Hauptbahnhof | Am Hauptbahnhof 1, 1100 Wien           | WHB-01        | AC           |
      | Wien Hauptbahnhof | Am Hauptbahnhof 1, 1100 Wien           | WHB-02        | AC           |
      | Wien Hauptbahnhof | Am Hauptbahnhof 1, 1100 Wien           | WHB-03        | DC           |
      | Wien Hauptbahnhof | Am Hauptbahnhof 1, 1100 Wien           | WHB-04        | DC           |
      | Wien Hauptbahnhof | Am Hauptbahnhof 1, 1100 Wien           | WHB-05        | DC           |
      | Wien Mitte        | Landstrasser Hauptstrasse 1, 1030 Wien | WMI-01        | AC           |
      | Wien Mitte        | Landstrasser Hauptstrasse 1, 1030 Wien | WMI-02        | AC           |
      | Wien Mitte        | Landstrasser Hauptstrasse 1, 1030 Wien | WMI-03        | DC           |
      | Wien Mitte        | Landstrasser Hauptstrasse 1, 1030 Wien | WMI-04        | DC           |
      | Wien Westbahnhof  | Europaplatz 2, 1150 Wien               | WWB-01        | AC           |
      | Wien Westbahnhof  | Europaplatz 2, 1150 Wien               | WWB-02        | AC           |
      | Wien Westbahnhof  | Europaplatz 2, 1150 Wien               | WWB-03        | DC           |
      | Wien Praterstern  | Praterstern 1, 1020 Wien               | WPS-01        | AC           |
      | Wien Praterstern  | Praterstern 1, 1020 Wien               | WPS-02        | DC           |
      | Wien Floridsdorf  | Franz-Jonas-Platz 1, 1210 Wien         | WFL-01        | AC           |
      | Wien Floridsdorf  | Franz-Jonas-Platz 1, 1210 Wien         | WFL-02        | AC           |
      | Wien Floridsdorf  | Franz-Jonas-Platz 1, 1210 Wien         | WFL-03        | DC           |
      | Wien Donauzentrum | Wagramer Strasse 94, 1220 Wien         | WDZ-01        | AC           |
      | Wien Donauzentrum | Wagramer Strasse 94, 1220 Wien         | WDZ-02        | AC           |
      | Wien Donauzentrum | Wagramer Strasse 94, 1220 Wien         | WDZ-03        | DC           |
      | Wien Donauzentrum | Wagramer Strasse 94, 1220 Wien         | WDZ-04        | DC           |
      | Wien Meidling     | Philadelphiabruecke 1, 1120 Wien       | WME-01        | AC           |
      | Wien Meidling     | Philadelphiabruecke 1, 1120 Wien       | WME-02        | DC           |
      | Wien Hietzing     | Hietzinger Kai 1, 1130 Wien            | WHI-01        | AC           |
      | Wien Hietzing     | Hietzinger Kai 1, 1130 Wien            | WHI-02        | AC           |
      | Wien Simmering    | Simmeringer Hauptstrasse 96, 1110 Wien | WSI-01        | AC           |
      | Wien Simmering    | Simmeringer Hauptstrasse 96, 1110 Wien | WSI-02        | DC           |
      | Wien Simmering    | Simmeringer Hauptstrasse 96, 1110 Wien | WSI-03        | DC           |
      | Wien Seestadt     | Hannah-Arendt-Platz 1, 1220 Wien       | WSE-01        | AC           |
      | Wien Seestadt     | Hannah-Arendt-Platz 1, 1220 Wien       | WSE-02        | AC           |
      | Wien Seestadt     | Hannah-Arendt-Platz 1, 1220 Wien       | WSE-03        | AC           |
      | Wien Seestadt     | Hannah-Arendt-Platz 1, 1220 Wien       | WSE-04        | DC           |
      | Wien Seestadt     | Hannah-Arendt-Platz 1, 1220 Wien       | WSE-05        | DC           |
    When the Owner reads all Charging Stations
    Then the list of Charging Stations contains 10 Charging Stations
    And every Charging Station has between 2 and 5 Charge Points

  Scenario: Owner reads the Charge Points of one Charging Station
    Given the Charging Station "Wien Hauptbahnhof" has the following Charge Points:
      | chargePointID | chargingMode |
      | WHB-01        | AC           |
      | WHB-02        | DC           |
    When the Owner reads the Charge Points of the Charging Station "Wien Hauptbahnhof"
    Then the Charging Station "Wien Hauptbahnhof" has 2 Charge Points
    And the Charge Point "WHB-02" has the Charging Mode "DC" and the Operating Status "AVAILABLE"