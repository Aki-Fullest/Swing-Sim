with Ada.Text_IO; use Ada.Text_IO;

package Elevator is

   -- Strongly typed ranges: the compiler/runtime enforces these bounds
   subtype Floor_Number is Integer range 1 .. 10;
   subtype Weight_Kg is Integer range 0 .. 1000;

   type Direction is (Up, Down, Idle);

   type Elevator_State is record
      Current_Floor : Floor_Number := 1;
      Moving : Direction := Idle;
      Load : Weight_Kg := 0;
      Door_Open : Boolean := False;
   end record;

   -- Exceptions for contract violations
   Overweight_Error : exception;
   Invalid_Floor : exception;

   -- Public operations
   procedure Request_Floor (E : in out Elevator_State; Target : Floor_Number);
   procedure Load_Passenger (E : in out Elevator_State; Weight : Weight_Kg);
   procedure Unload_All (E : in out Elevator_State);
   function  Status (E : Elevator_State) return String;

end Elevator;
