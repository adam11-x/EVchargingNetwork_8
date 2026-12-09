Feature: manage Charging Stations
  As Owner, I want to manage Charging Stations,
  so that Customers can find locations to charge their Electric Vehicle.

  Background:
    Given an empty list of Charging Stations

  # US-O1.1 create Charging Station
  Scenario: Owner creates a Charging Station
    When the Owner creates a Charging Station "Wien Hauptbahnhof" with address "Am Hauptbahnhof 1, 1100 Wien"
    Then the list of Charging Stations contains 1 Charging Station
    And the Charging Station "Wien Hauptbahnhof" has the address "Am Hauptbahnhof 1, 1100 Wien"

  Scenario: Charging Station without address is rejected
    When the Owner creates a Charging Station "Wien Mitte" with address ""
    Then the Charging Station is rejected with the message "Name and address are required"
    And the list of Charging Stations contains 0 Charging Stations

  Scenario: Charging Station with an existing name is rejected
    Given the Owner creates a Charging Station "Wien Hauptbahnhof" with address "Am Hauptbahnhof 1, 1100 Wien"
    When the Owner creates a Charging Station "Wien Hauptbahnhof" with address "Favoritenstrasse 10, 1100 Wien"
    Then the Charging Station is rejected with the message "Charging Station name already exists"
    And the list of Charging Stations contains 1 Charging Station

  # US-O1.2 read Charging Stations
  Scenario: Owner reads all Charging Stations of the network
    Given the following Charging Stations:
      | name              | address                                |
      | Wien Hauptbahnhof | Am Hauptbahnhof 1, 1100 Wien           |
      | Wien Mitte        | Landstrasser Hauptstrasse 1, 1030 Wien |
      | Wien Westbahnhof  | Europaplatz 2, 1150 Wien               |
      | Wien Praterstern  | Praterstern 1, 1020 Wien               |
      | Wien Floridsdorf  | Franz-Jonas-Platz 1, 1210 Wien         |
      | Wien Donauzentrum | Wagramer Strasse 94, 1220 Wien         |
      | Wien Meidling     | Philadelphiabruecke 1, 1120 Wien       |
      | Wien Hietzing     | Hietzinger Kai 1, 1130 Wien            |
      | Wien Simmering    | Simmeringer Hauptstrasse 96, 1110 Wien |
      | Wien Seestadt     | Hannah-Arendt-Platz 1, 1220 Wien       |
    When the Owner reads all Charging Stations
    Then the list of Charging Stations contains 10 Charging Stations

  Scenario: Owner reads one Charging Station by its name
    Given the Owner creates a Charging Station "Wien Mitte" with address "Landstrasser Hauptstrasse 1, 1030 Wien"
    When the Owner reads the Charging Station "Wien Mitte"
    Then the Charging Station "Wien Mitte" has the address "Landstrasser Hauptstrasse 1, 1030 Wien"