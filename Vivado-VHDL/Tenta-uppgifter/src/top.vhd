library ieee;
use ieee.std_logic_1164.all;
use ieee.numeric_std.all;

entity top is
  port (
    clk     : in std_logic;
    reset_n : in std_logic;
    
    a       : in std_logic_vector(31 downto 0);
    b       : in std_logic_vector(31 downto 0);
    key_a   : in std_logic;
    bit_b   : in std_logic;
    c       : in std_logic;
    
    output_q: out std_logic;
    count   : out std_logic_vector(3 downto 0)
  );
end entity top;

architecture rtl of top is

signal key_a_r  : std_logic;
signal key_a_2r : std_logic;
signal bit_b_r  : std_logic;
signal bit_b_2r : std_logic;
signal bit_b_xr : std_logic;
signal c_r      : std_logic;

signal a_greater_than_b : std_logic;
signal ab_choice        : std_logic;
--signal output_q_reg0    : std_logic; 

signal count_unsigned   : unsigned(3 downto 0);
begin
    count <= std_logic_vector(count_unsigned);
    ab_choice <= key_a_2r when a_greater_than_b = '1' else bit_b_xr;


p_double_sync : process(clk)
begin
    if rising_edge(clk) then
        key_a_r  <= key_a;
        key_a_2r <= key_a_r;
        
        bit_b_r  <= bit_b;
        bit_b_2r <= bit_b_r; 
        bit_b_xr <= bit_b_2r;
        
        c_r      <= c;
    end if;
end process p_double_sync;


p_main : process(clk)
variable sum_a : integer;
variable sum_b : integer;
begin
    if rising_edge(clk) then
        sum_a := to_integer(signed(a));
        sum_b := to_integer(signed(b));
        
        if sum_a > sum_b then
            a_greater_than_b <= '1';
        else 
            a_greater_than_b <= '0';
        end if;
        
        output_q       <= ab_choice and c_r;
        count_unsigned <= count_unsigned + 1;
    end if;
    
    if reset_n = '0' then
        count_unsigned <= "0000";
        output_q <= '0';
    end if;
end process p_main;

end architecture rtl;
