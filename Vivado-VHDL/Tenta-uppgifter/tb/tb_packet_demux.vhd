library ieee;
  use ieee.std_logic_1164.all;
  use std.env.all;

entity tb_packet_demux is
end entity;

architecture sim of tb_packet_demux is
  
    signal clk              : std_logic;
    signal reset          : std_logic;
    signal in_data      : std_logic_vector(7 downto 0);
    signal in_data_valid : std_logic;
    signal in_data_last     : std_logic;
    signal out_data0              : std_logic_vector(7 downto 0);
    signal out_data0_valid          : std_logic;
    signal out_data0_last    : std_logic;
    signal out_data1              : std_logic_vector(7 downto 0);
    signal out_data1_valid          : std_logic;
    signal out_data1_last    : std_logic;
    signal packet_length_error : std_logic;
    
    constant wait_per       : time := 20 ns;
    
begin

    uut: entity work.packet_demux(rtl)
        port map(
            clk         => clk,
            reset       => reset,    -- Active high reset
            -- Continue below
        
            in_data         => in_data,
            in_data_valid   => in_data_valid,
            in_data_last    =>in_data_last,
        
            out_data0        => out_data0,
            out_data0_valid  =>out_data0_valid,
            out_data0_last   => out_data0_last,
        
            packet_length_error => packet_length_error,
            out_data1        => out_data1,
            out_data1_valid  => out_data1_valid,
            out_data1_last   => out_data1_last
        );
        
  p_reset : process
  begin 
    reset <= '1';
    wait for 2 * wait_per;
    reset <= '0';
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
    
    wait until reset = '0';
    wait for wait_per;
    
    -- start sim --
    in_data_valid <= '1';
    in_data <= x"00";
    wait for wait_per;
    
    in_data <= x"01";
    wait for wait_per;
    
    in_data <= x"02";
    in_data_last <= '1';
    wait for wait_per;
    
    in_data_last <= '0';
    in_data_valid <= '0';
    wait for wait_per * 2;
    
    in_data_valid <= '1';
    
    in_data <= x"F0";
    wait for wait_per;
    in_data <= x"01";
    wait for wait_per;
    in_data <= x"02";
    wait for wait_per;
    in_data <= x"03";
    wait for wait_per;
    in_data <= x"04";
    wait for wait_per;
    in_data <= x"05";
    wait for wait_per;
    in_data <= x"06";
    wait for wait_per;
    in_data <= x"08";
    in_data_last <= '1';
    wait for wait_per;
    
    in_data_last <= '0';
    in_data_valid <= '0';

    -- finsihed --
    wait for 4* wait_per;
    std.env.finish;
  end process;
end architecture;
