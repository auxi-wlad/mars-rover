from mars_rover.rover import Rover


def test_starts_at_origin_facing_north():
    rover = Rover()
    assert rover.execute("") == "0:0:N"


def test_follows_move_and_turn_commands():
    rover = Rover()
    assert rover.execute("MMRMMLM") == "2:3:N"
