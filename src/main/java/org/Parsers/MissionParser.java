package org.Parsers;

import org.Base.Mission;

import java.io.File;
import java.io.IOException;

public abstract class MissionParser
{
    public abstract Mission parse(File file) throws IOException;
}

