library ieee;
  use ieee.std_logic_1164.all;
  use std.env.all;

entity tb_pattern_detect is
end entity;

architecture sim of tb_pattern_detect is
  
    signal clk              : std_logic;
    signal reset_n          : std_logic;
    signal pattern_input    : std_logic;
    signal pattern_detected : std_logic;
    
    constant wait_per       : time := 20 ns;
    
begin

    uut: entity work.pattern_detect(rtl)
        port map(
            clk              => clk,
            reset_n          => reset_n,
            pattern_input    => pattern_input,
            pattern_detected => pattern_detected
        );
        
  p_reset : process
  begin 
    reset_n <= '0';
    wait for 2 * wait_per;
    reset_n <= '1';
    wait;
  end process p_reset;
  
  p_clock : process
  begin
    clk <= '1';
    wait for wait_per / 2;
    clk <= '0';
    wait for wait_per / 2;
  end process p_clock;
  
  stim: process
  begin
    pattern_input <= '1';
    wait until reset_n = '1';
    wait for wait_per;
    
    --First cirrect pattern --
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '1';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '1';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '1';
    wait for wait_per * 2;
    
    
    -- second pattern, incorrect --
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '1';
    wait for wait_per;
    
    pattern_input <= '1';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '1';
    wait for wait_per * 2;
    
    -- Third pattern, start wrong then right --
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '1';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '1';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '1';
    wait for wait_per;
    
    -- right part --
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '1';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '1';
    wait for wait_per;
    
    pattern_input <= '0';
    wait for wait_per;
    
    pattern_input <= '1';
    wait for wait_per * 2;
    
    
    
    -- finsihed --
    wait for 4* wait_per;
    std.env.finish;
  end process;
end architecture;
