library IEEE;
use IEEE.STD_LOGIC_1164.ALL;
use IEEE.NUMERIC_STD.ALL;

entity tenta_rtl_20230313 is
Port (
    clk         : in  std_logic;
    reset_n     : in  std_logic;
    in_a        : in  std_logic;
    in_b        : in  std_logic;
    in_c        : in  std_logic;
    in_d        : in  std_logic;
    or_in_a     : in  std_logic;
    or_in_b     : in  std_logic;
    value_a     : in  std_logic_vector(3 downto 0);
    value_b     : in  std_logic_vector(3 downto 0);
    sel         : in  std_logic_vector(1 downto 0);
    
    sum_ab      : out std_logic_vector(4 downto 0);
    mux_out     : out std_logic;
    a_or_b      : out std_logic);
end tenta_rtl_20230313;

architecture rtl of tenta_rtl_20230313 is

begin
    a_or_b <= or_in_a or or_in_b;
    
    p_main : process(clk)
    variable data : std_logic_vector(3 downto 0);
    begin
        if rising_edge(clk) then
            data := in_d & in_c & in_b & in_a;
            sum_ab  <= std_logic_vector(unsigned("0" & value_a) + unsigned("0" & value_b));
            
            mux_out <= data(to_integer(unsigned(sel)));
            
        end if;
        
        if reset_n = '0' then
            mux_out <= '0';
        end if;
    end process p_main;

end rtl;
