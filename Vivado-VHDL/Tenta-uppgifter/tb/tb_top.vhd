library ieee;
  use ieee.std_logic_1164.all;
  use std.env.all;

entity tb_top is
end entity;

architecture sim of tb_top is
  

begin


  stim: process
  begin
    
    std.env.finish;
  end process;
end architecture;
