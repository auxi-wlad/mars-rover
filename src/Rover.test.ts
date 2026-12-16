import { describe, it, expect } from "vitest";
import { Rover } from "./Rover";

describe("Rover", () => {
  it("starts at origin facing north", () => {
    const rover = new Rover();
    expect(rover.execute("")).toBe("0:0:N");
  });

  it("follows move and turn commands", () => {
    const rover = new Rover();
    expect(rover.execute("MMRMMLM")).toBe("2:3:N");
  });
});
